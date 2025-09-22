package com.cjc.app.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

import org.hibernate.annotations.DynamicUpdate;

@XmlRootElement
@Entity
@Table(name = "ProductInfo")
@DynamicUpdate
public class Product 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ProductId")
	private int pId;
	
	@Column(name = "ProductName")
	private String pName;
	
	@Column(name = "ProductPrize")
	private String pPrize;
	
	@Column(name = "ProductColor")
	private String pColor;
	
	
	public Product(int pId, String pName, String pPrize, String pColor) {
		super();
		this.pId = pId;
		this.pName = pName;
		this.pPrize = pPrize;
		this.pColor = pColor;
	}
	
	
	public Product() {
		super();
	}


	public int getpId() {
		return pId;
	}
	public void setpId(int pId) {
		this.pId = pId;
	}
	public String getpName() {
		return pName;
	}
	public void setpName(String pName) {
		this.pName = pName;
	}
	public String getpPrize() {
		return pPrize;
	}
	public void setpPrize(String pPrize) {
		this.pPrize = pPrize;
	}
	public String getpColor() {
		return pColor;
	}
	public void setpColor(String pColor) {
		this.pColor = pColor;
	}


	@Override
	public String toString() {
		return "Product [pId=" + pId + ", pName=" + pName + ", pPrize=" + pPrize + ", pColor=" + pColor + "]";
	}
	
	
	

}
