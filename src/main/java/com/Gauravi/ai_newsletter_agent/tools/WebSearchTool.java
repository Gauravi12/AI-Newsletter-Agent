package com.Gauravi.ai_newsletter_agent.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Component
public class WebSearchTool {
    @Value("${tavily.api-key}")
    private String tavilyApiKey;

    private final WebClient webClient = WebClient.builder().baseUrl("https://api.tavily.com").build();

    @Tool(description = "Search the internet for latest news and information on any topic")
    public String webSearch(String query){
        Map<String , Object> request = Map.of(
                "api_key" , tavilyApiKey,
                "query" , query,
                "search_depth" , "basic",
                "max_results" , 3
        );

        Map responce = webClient.post().
                uri("/search").
                bodyValue(request).
                retrieve().
                bodyToMono(Map.class).
                block();

        var results = (List<?>) responce.get("results");
        StringBuilder sb = new StringBuilder();

        for(Object r : results){
            Map<?,?> result = (Map<?,?>)r;
            sb.append("Title : ").append(result.get("title")).append("\n");
            sb.append("Content : ").append(result.get("content")).append("\n");
            sb.append("URL : ").append(result.get("url")).append("\n");
        }

        System.out.println("TOOL CALLED");
        System.out.println(query);
        System.out.println(sb.toString());

        return sb.toString();
    }

}
