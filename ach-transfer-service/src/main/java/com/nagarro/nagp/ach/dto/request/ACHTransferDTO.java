package com.nagarro.nagp.ach.dto.request;

import java.util.Date;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;

/**
 * @author laxmanthagan
 *
 */
@JsonDeserialize(builder = ACHTransferDTO.Builder.class)
public class ACHTransferDTO {
	private Long accountNumber;
	private Double debitAmount;
	private Double creditAmount;
	private Double balanceAmount;
	private String accountStatus;
	private Date lastAccessDate;
	private String remarks;

	public ACHTransferDTO() {
	}
	public ACHTransferDTO(Builder builder) {
		this.accountNumber = builder.accountNumber;
		this.debitAmount = builder.debitAmount;
		this.creditAmount = builder.creditAmount;
		this.balanceAmount = builder.balanceAmount;
		this.accountStatus = builder.accountStatus;
		this.lastAccessDate = builder.lastAccessDate;
		this.remarks = builder.remarks;
	}

	public Long getAccountNumber() {
		return accountNumber;
	}

	public Double getDebitAmount() {
		return debitAmount;
	}

	public Double getCreditAmount() {
		return creditAmount;
	}

	public Double getBalanceAmount() {
		return balanceAmount;
	}

	public String getAccountStatus() {
		return accountStatus;
	}

	public Date getLastAccessDate() {
		return lastAccessDate;
	}

	public String getRemarks() {
		return remarks;
	}

	@JsonPOJOBuilder(buildMethodName = "create", withPrefix = "set")
	public static class Builder {
		private Long accountNumber;
		private Double debitAmount;
		private Double creditAmount;
		private Double balanceAmount;
		private String accountStatus;
		private Date lastAccessDate;
		private String remarks;

		public Builder() {

		}

		public Builder accountNumber(final Long accountNumber) {
			this.accountNumber = accountNumber;
			return this;
		}


		public Builder debitAmount(final Double debitAmount) {
			this.debitAmount = debitAmount;
			return this;
		}

		public Builder creditAmount(final Double creditAmount) {
			this.creditAmount = creditAmount;
			return this;
		}

		public Builder balanceAmount(final Double balanceAmount) {
			this.balanceAmount = balanceAmount;
			return this;
		}

		public Builder accountStatus(final String accountStatus) {
			this.accountStatus = accountStatus;
			return this;
		}

		public Builder lastAccessDate(final Date lastAccessDate) {
			this.lastAccessDate = lastAccessDate;
			return this;
		}

		public Builder remarks(final String remarks) {
			this.remarks = remarks;
			return this;
		}

		public ACHTransferDTO build() {
			return new ACHTransferDTO(this);
		}
	}

}
