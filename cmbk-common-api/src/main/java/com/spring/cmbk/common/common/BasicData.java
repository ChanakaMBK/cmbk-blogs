package com.spring.cmbk.common.common;

import java.io.Serializable;
import java.util.Date;

/**
 * The Class BasicData.
 *
 * @author ChanakaKarunarathna
 */

public class BasicData implements Serializable {

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 2201815156880240962L;

	/** The created date. */
	protected Date createdDate;

	/** The modified date. */
	protected Date modifiedDate;

	/** The is deleted. */
	protected boolean isDeleted = false;

	/**
	 * Instantiates a new basic data.
	 */
	public BasicData() {
	}

	/**
	 * Instantiates a new basic data.
	 *
	 * @param createdDate the created date
	 * @param modifiedDate the modified date
	 * @param isDeleted the is deleted
	 */
	public BasicData(Date createdDate, Date modifiedDate, boolean isDeleted) {
		super();
		this.createdDate = createdDate;
		this.modifiedDate = modifiedDate;
		this.isDeleted = isDeleted;
	}

	/**
	 * Gets the created date.
	 *
	 * @return the created date
	 */
	public Date getCreatedDate() {
		return createdDate;
	}

	/**
	 * Sets the created date.
	 *
	 * @param createdDate the new created date
	 */
	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	/**
	 * Gets the modified date.
	 *
	 * @return the modified date
	 */
	public Date getModifiedDate() {
		return modifiedDate;
	}

	/**
	 * Sets the modified date.
	 *
	 * @param modifiedDate the new modified date
	 */
	public void setModifiedDate(Date modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	/**
	 * Checks if is deleted.
	 *
	 * @return true, if is deleted
	 */
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * Sets the deleted.
	 *
	 * @param isDeleted the new deleted
	 */
	public void setDeleted(boolean isDeleted) {
		this.isDeleted = isDeleted;
	}

}
