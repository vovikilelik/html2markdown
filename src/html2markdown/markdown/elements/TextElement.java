/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package html2markdown.markdown.elements;

import html2markdown.markdown.MarkdownElement;
import html2markdown.markdown.MarkdownRenderer;

/**
 *
 * @author svinokot
 */
public class TextElement extends MarkdownElement {
	protected final String value;

	public TextElement(String value, String type) {
		super(type);
		this.value = value;
	}

	public TextElement(String value) {
		this(value, "#text");
	}

	@Override
	public String render(MarkdownRenderer.Options options) {
		return value;
	}
}
