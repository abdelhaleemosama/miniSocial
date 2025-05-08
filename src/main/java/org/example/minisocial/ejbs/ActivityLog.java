package org.example.minisocial.ejbs;

import java.time.Instant;
import java.util.Date;

import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
public class ActivityLog {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long logId;

	    @ManyToOne(optional = false)
	    @JoinColumn(name = "userId")
	    private User user;

	    @NotNull
	    private String action;

	    @NotNull
	    @Temporal(TemporalType.DATE)
	    private Date createdAt;

	    @NotNull
	    @Size(max = 3000)
	    private String details;


		public ActivityLog() {};


		public ActivityLog(User user, @NotNull String action, @NotNull @Size(max = 3000) String details) {
			this.user = user;
			this.action = action;
			this.createdAt = Date.from(Instant.now());
			this.details = details;
		}


		public Long getLogId() {
			return logId;
		}


		public void setLogId(Long logId) {
			this.logId = logId;
		}


		public User getUser() {
			return user;
		}


		public void setUser(User user) {
			this.user = user;
		}


		public String getAction() {
			return action;
		}


		public void setAction(String action) {
			this.action = action;
		}


		public Date getCreatedAt() {
			return createdAt;
		}


		public void setCreatedAt(Date createdAt) {
			this.createdAt = createdAt;
		}


		public String getDetails() {
			return details;
		}


		public void setDetails(String details) {
			this.details = details;
		}
}
