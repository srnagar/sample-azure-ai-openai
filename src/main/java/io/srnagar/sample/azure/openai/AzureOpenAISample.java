package io.srnagar.sample.azure.openai;

import com.azure.ai.openai.OpenAIClient;
import com.azure.ai.openai.OpenAIClientBuilder;
import com.azure.ai.openai.models.*;
import com.azure.core.credential.AzureKeyCredential;
import com.azure.identity.DefaultAzureCredentialBuilder;

import java.util.ArrayList;
import java.util.List;

/**
 * A sample application demonstrating how to use Azure OpenAI with Java SDK.
 * This sample shows both API key authentication and Azure Active Directory authentication.
 */
public class AzureOpenAISample {

    // Configuration - Replace with your actual values
    private static final String AZURE_OPENAI_ENDPOINT = System.getenv("AZURE_OPENAI_ENDPOINT");
    private static final String AZURE_OPENAI_API_KEY = System.getenv("AZURE_OPENAI_API_KEY");
    private static final String DEPLOYMENT_NAME = System.getenv("AZURE_OPENAI_DEPLOYMENT_NAME");

    public static void main(String[] args) {
        System.out.println("Azure OpenAI Java SDK Sample");
        System.out.println("=============================");

        if (AZURE_OPENAI_ENDPOINT == null) {
            System.err.println("Error: AZURE_OPENAI_ENDPOINT environment variable is not set.");
            System.err.println("Please set the following environment variables:");
            printEnvironmentVariables();
            return;
        }

        try {
            // Create OpenAI client
            OpenAIClient client = createOpenAIClient();

            // Example 1: Simple text completion
            System.out.println("\n1. Simple Text Completion:");
            performTextCompletion(client);

            // Example 2: Chat completion
            System.out.println("\n2. Chat Completion:");
            performChatCompletion(client);

        } catch (Exception e) {
            System.err.println("Error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Creates an OpenAI client using either API key or Azure AD authentication.
     */
    private static OpenAIClient createOpenAIClient() {
        OpenAIClientBuilder builder = new OpenAIClientBuilder()
                .endpoint(AZURE_OPENAI_ENDPOINT);

        if (AZURE_OPENAI_API_KEY != null && !AZURE_OPENAI_API_KEY.isEmpty()) {
            System.out.println("Using API Key authentication");
            builder.credential(new AzureKeyCredential(AZURE_OPENAI_API_KEY));
        } else {
            System.out.println("Using Azure Active Directory authentication");
            builder.credential(new DefaultAzureCredentialBuilder().build());
        }

        return builder.buildClient();
    }

    /**
     * Demonstrates simple text completion using the legacy completions API.
     */
    private static void performTextCompletion(OpenAIClient client) {
        String prompt = "The benefits of renewable energy include";

        CompletionsOptions completionsOptions = new CompletionsOptions(List.of(prompt))
                .setMaxTokens(100)
                .setTemperature(0.7);

        try {
            Completions completions = client.getCompletions(getDeploymentName(), completionsOptions);

            for (Choice choice : completions.getChoices()) {
                System.out.println("Completion: " + choice.getText().trim());
            }
        } catch (Exception e) {
            System.err.println("Text completion failed: " + e.getMessage());
        }
    }

    /**
     * Demonstrates chat completion using the chat API.
     */
    private static void performChatCompletion(OpenAIClient client) {
        List<ChatRequestMessage> chatMessages = new ArrayList<>();
        chatMessages.add(new ChatRequestSystemMessage("You are a helpful assistant that provides clear and concise answers."));
        chatMessages.add(new ChatRequestUserMessage("What are three key benefits of cloud computing?"));

        ChatCompletionsOptions chatCompletionsOptions = new ChatCompletionsOptions(chatMessages)
                .setMaxTokens(150)
                .setTemperature(0.7);

        try {
            ChatCompletions chatCompletions = client.getChatCompletions(getDeploymentName(), chatCompletionsOptions);

            for (ChatChoice choice : chatCompletions.getChoices()) {
                ChatResponseMessage message = choice.getMessage();
                System.out.println("Assistant: " + message.getContent());
            }
        } catch (Exception e) {
            System.err.println("Chat completion failed: " + e.getMessage());
        }
    }

    /**
     * Gets the deployment name from environment variable or returns a default.
     */
    private static String getDeploymentName() {
        return DEPLOYMENT_NAME != null ? DEPLOYMENT_NAME : "gpt-35-turbo";
    }

    /**
     * Prints the required environment variables.
     */
    private static void printEnvironmentVariables() {
        System.out.println("Required environment variables:");
        System.out.println("  AZURE_OPENAI_ENDPOINT=https://your-resource.openai.azure.com/");
        System.out.println("  AZURE_OPENAI_DEPLOYMENT_NAME=your-deployment-name");
        System.out.println("\nOptional (for API key auth):");
        System.out.println("  AZURE_OPENAI_API_KEY=your-api-key");
        System.out.println("\nIf API key is not provided, Azure Active Directory authentication will be used.");
    }
}