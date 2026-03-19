/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package html2markdown.markdown;

import java.util.ArrayList;
import java.util.List;
import html2markdown.parser.Element;

/**
 *
 * @author svinokot
 */
public abstract class MarkdownElement implements Element<MarkdownRenderer.Options> {
	private final String type;

	private final List<Element> children = new ArrayList<>();

	public MarkdownElement(String type) {
		this.type = type;
	}

	public String getType() {
		return type;
	}

	@Override
	public List<Element> getChildren() {
		return this.children;
	}


	@Override
	public String toString() {
		String t = this.type + " " + "\n";
		if (this.children != null && !this.children.isEmpty()) {
			t += "  " + this.children.toString();
		}
		
		return t;
	}
}
