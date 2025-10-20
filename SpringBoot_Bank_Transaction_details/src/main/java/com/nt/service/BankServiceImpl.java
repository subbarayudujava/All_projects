package com.nt.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nt.entity.UserAccount;
import com.nt.repository.UserAccountRepository;

import jakarta.mail.internet.MimeMessage;

@Service
@Transactional
public class BankServiceImpl implements TransactionService {

	@Autowired
	private UserAccountRepository repository;

	@Autowired
	private JavaMailSender sender;
	
	@Autowired
	private SmsService smsService;

	@Override
	@Transactional
	public String deposit(String accountNumber, Double amount) {
		UserAccount user = repository.findByAccountNumber(accountNumber);
		if (user == null) {
			throw new RuntimeException("Account not found!");
		}
		Double beforeBalance = user.getBalance();
		user.setBalance(beforeBalance + amount);
		repository.save(user);

		String msg = String.format("Your A/C XXXXX%s Credited INR %.2f. Avl Balance INR %.2f - SBI",
				accountNumber.substring(accountNumber.length() - 6), amount, user.getBalance());
           // Send email notification
		       sendEmail(user.getUserMailId(), "Deposit Alert", msg);
		// Send SMS notification
        		smsService.sendSms(user.getUserMobileNumber(), msg);
        		
		return msg;
	}

	@Override
	@Transactional
	public String transfer(String fromAccount, String toAccount, Double amount) {
		UserAccount sender = repository.findByAccountNumber(fromAccount);
		UserAccount receiver = repository.findByAccountNumber(toAccount);

		if (sender == null || receiver == null) {
			throw new RuntimeException("Invalid account number!");
		}
		if (sender.getBalance() < amount) {
			throw new RuntimeException("Insufficient balance!");
		}

		Double beforeSender = sender.getBalance();
		Double beforeReceiver = receiver.getBalance();

		sender.setBalance(beforeSender - amount);
		receiver.setBalance(beforeReceiver + amount);

		repository.save(sender);
		repository.save(receiver);

		// Message like bank SMS
		String msg= "Your A/C XXXXX" + fromAccount.substring(fromAccount.length() - 6) + " Debited INR " + amount + " on "
				+ LocalDate.now() + " -Transferred to Mr. " + receiver.getUsername() + ". Avl Balance INR "
				+ sender.getBalance() + "-SBI";
		// Send email notification
			sendEmail(sender.getUserMailId(), "Transfer Alert", msg);
				// Send SMS notification
				
		smsService.sendSms(sender.getUserMobileNumber(), msg); 
		return "Transfer successful! " + msg;
	}

	public UserAccount getUserByAccountNumber(String accountNumber) {
		return repository.findByAccountNumber(accountNumber);
	}

	private void sendEmail(String to, String subject, String body) {
		try {
			MimeMessage message = sender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(message, true);
			helper.setTo(to);
			helper.setSubject(subject);
			helper.setText(body, true);
			sender.send(message);
		} catch (Exception e) {
			throw new RuntimeException("Email sending failed: " + e.getMessage());
		}

	}
	@Override
	public Iterable<UserAccount> getAllEmployees() {
		// TODO Auto-generated method stub
		if (repository.count() > 0) {
			return repository.findAll();
		}
		return null;
	}
	@Override
	public String registerEmployee(UserAccount emp) {
		repository.save(emp);
		return "Employee registered successfully with ID: " + emp.getId();
	}

	@Override
	public UserAccount getEmployeeById(Long id) {
		// TODO Auto-generated method stub
		if (id == null) {
			throw new IllegalArgumentException("ID cannot be null");
		}
		
		// Fetching employee by ID
	UserAccount  ua1=  repository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found with ID: " + id));
		
		return ua1;
	}

	@Override
	public String deleteEmployee(Long id) {
		// TODO Auto-generated method stub
		
		if (id == null) {
			throw new IllegalArgumentException("ID cannot be null");
		}
		// Check if employee exists before deleting
		// Deleting employee by ID
		
		if (repository.existsById(id)) {
			repository.deleteById(id);
			return "Employee deleted successfully with ID: " + id;
		}
		return "Employee not found with ID: " + id;
	}
}
