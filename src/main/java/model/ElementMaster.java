package model;

import java.io.Serializable;

public class ElementMaster implements Serializable {

	private static final long serialVersionUID = 1L;

	private int elementId;
	private String elementName;

	public ElementMaster() {
	}

	public ElementMaster(int elementId, String elementName) {
		this.elementId = elementId;
		this.elementName = elementName;
	}

	public int getElementId() {
		return elementId;
	}

	public void setElementId(int elementId) {
		this.elementId = elementId;
	}

	public String getElementName() {
		return elementName;
	}

	public void setElementName(String elementName) {
		this.elementName = elementName;
	}
}