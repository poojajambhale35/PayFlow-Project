package com.payflow.backend.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String paymentId;

    private Double amount;

    private String status;

    private Date date;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

	public Payment() {
		super();
	}
	public Payment(Long id, String paymentId, Double amount, String status, Date date, User user) {
		super();
		this.id = id;
		this.paymentId = paymentId;
		this.amount = amount;
		this.status = status;
		this.date = date;
		this.user = user;
	}
	// Getters & Setters

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(String paymentId) {
		this.paymentId = paymentId;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

    
	
    
}
