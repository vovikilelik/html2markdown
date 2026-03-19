/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package html2markdown.parser;

import java.util.ArrayList;
import java.util.Stack;
import org.jsoup.nodes.Node;

/**
 *
 * @author svinokot
 */
public class Parser {

	public static Iterable<Element> parse(Renderer renderer, Node htmlNode) {
		ArrayList<Element> result = new ArrayList<>();
		
		Stack<Renderer.Entry> queue = new Stack<>();
		queue.push(new Renderer.Entry(null, htmlNode));
		
		while (!queue.isEmpty()) {
			Renderer.Entry current = queue.pop();
			
			Renderer.RenderResult renderResult = renderer.render(current.htmlNode());
			
			if (renderResult == null) {
				for (var child: renderer.getChildren(current.htmlNode())) {
					queue.push(
						new Renderer.Entry(current.parent(), child)
					);
				}
			} else {
				Element element = renderResult.element();
				Iterable<Renderer.Entry> entries = renderResult.entries();
				
				if (element == null && entries == null) {
					continue;
				}
				
				if (current.parent() == null) {
					result.add(element);
				} else {
					current.parent().getChildren().addFirst(element);
				}

				if (entries != null) {
					for (var child: entries) {
						queue.push(
							new Renderer.Entry(child.parent(), child.htmlNode())
						);
					}
				}
			}
		}
		
		return result.reversed();
	}
}
