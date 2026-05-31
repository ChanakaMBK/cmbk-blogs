package com.spring.cmbk.product.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Objects;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.util.StringUtils;

import com.spring.cmbk.common.common.BasicData;
import com.spring.cmbk.common.exception.ProductServiceException;

/**
 * The Class Product.
 *
 * @author ChanakaKarunarathna
 */

@Document
public class Product extends BasicData implements Serializable {

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 7377401572416949596L;

	/** The product id. */
	@Id
	private String productId;

	/** The product name. */
	private String productName;

	/** The product barnd. */
	private String productBarnd;

	/** The product quantity. */
	private Integer productQuantity;

	/** The product price. */
	private BigDecimal productPrice;

	/**
	 * Instantiates a new product.
	 */
	public Product() {
	}

	/**
	 * Instantiates a new product.
	 *
	 * @param productId       the product id
	 * @param productName     the product name
	 * @param productBarnd    the product barnd
	 * @param productQuantity the product quantity
	 * @param productPrice    the product price
	 */
	public Product(String productId, String productName, String productBarnd, Integer productQuantity,
			BigDecimal productPrice) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.productBarnd = productBarnd;
		this.productQuantity = productQuantity;
		this.productPrice = productPrice;
	}

	/**
	 * Instantiates a new product.
	 *
	 * @param productName     the product name
	 * @param productBarnd    the product barnd
	 * @param productQuantity the product quantity
	 * @param productPrice    the product price
	 */
	public Product(String productName, String productBarnd, Integer productQuantity, BigDecimal productPrice) {
		super();
		this.productName = productName;
		this.productBarnd = productBarnd;
		this.productQuantity = productQuantity;
		this.productPrice = productPrice;
	}

	/**
	 * Gets the product id.
	 *
	 * @return the product id
	 */
	public String getProductId() {
		return productId;
	}

	/**
	 * Sets the product id.
	 *
	 * @param productId the new product id
	 */
	public void setProductId(String productId) {
		this.productId = productId;
	}

	/**
	 * Gets the product name.
	 *
	 * @return the product name
	 */
	public String getProductName() {
		return productName;
	}

	/**
	 * Sets the product name.
	 *
	 * @param productName the new product name
	 */
	public void setProductName(String productName) {
		this.productName = productName;
	}

	/**
	 * Gets the product barnd.
	 *
	 * @return the product barnd
	 */
	public String getProductBarnd() {
		return productBarnd;
	}

	/**
	 * Sets the product barnd.
	 *
	 * @param productBarnd the new product barnd
	 */
	public void setProductBarnd(String productBarnd) {
		this.productBarnd = productBarnd;
	}

	/**
	 * Gets the product quantity.
	 *
	 * @return the product quantity
	 */
	public Integer getProductQuantity() {
		return productQuantity;
	}

	/**
	 * Sets the product quantity.
	 *
	 * @param productQuantity the new product quantity
	 */
	public void setProductQuantity(Integer productQuantity) {
		this.productQuantity = productQuantity;
	}

	/**
	 * Gets the product price.
	 *
	 * @return the product price
	 */
	public BigDecimal getProductPrice() {
		return productPrice;
	}

	/**
	 * Sets the product price.
	 *
	 * @param productPrice the new product price
	 */
	public void setProductPrice(BigDecimal productPrice) {
		this.productPrice = productPrice;
	}

	/**
	 * Update.
	 *
	 * @param product the product
	 */
	public void update(Product product) {

		if (!this.isDeleted()) {

			if (StringUtils.hasText(product.getProductName())) {
				this.productName = product.getProductName();
			}

			if (Objects.nonNull(product.getProductQuantity())) {
				this.productQuantity = product.getProductQuantity();
			}

			if (StringUtils.hasText(product.getProductBarnd())) {
				this.productBarnd = product.getProductBarnd();
			}

			if (Objects.nonNull(product.getProductPrice())) {
				this.productPrice = product.getProductPrice();
			}

			this.modifiedDate = Calendar.getInstance().getTime();
			
		} else {
			throw new ProductServiceException("This product is alraedy deleted");
		}

	}
}
