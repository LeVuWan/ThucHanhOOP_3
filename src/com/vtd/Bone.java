package com.vtd;

import java.util.Date;

public class Bone {
	private String source;
	private String size;
	private Date createAt;

	public Bone(String source, String size, Date createAt) {
		super();
		this.source = source;
		this.size = size;
		this.createAt = createAt;
	}

	public Bone() {
		super();
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getSize() {
		return size;
	}

	public void setSize(String size) {
		this.size = size;
	}

	public Date getCreateAt() {
		return createAt;
	}

	public void setCreateAt(Date createAt) {
		this.createAt = createAt;
	}

}
