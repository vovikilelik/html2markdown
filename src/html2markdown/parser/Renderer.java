/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package html2markdown.parser;

import org.jsoup.nodes.Node;

/**
 *
 * @author svinokot
 */
public interface Renderer {
	RenderResult render(Node htmlNode);
	default Iterable<Node> getChildren(Node parent) {
		return parent.childNodes();
	};
	
	public static record RenderResult(Element element, Iterable<Entry> entries) {};
	public static record Entry(Element parent, Node htmlNode) {};
}
