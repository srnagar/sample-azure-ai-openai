# Azure OpenAI Java Sample

This is a Maven project demonstrating how to use the Azure AI OpenAI client library with Java.

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher
- An Azure OpenAI resource with a deployed model

## Setup

### 1. Clone or download this project

### 2. Set up your Azure OpenAI resource

1. Create an Azure OpenAI resource in the Azure portal
2. Deploy a model (e.g., GPT-3.5 Turbo or GPT-4)
3. Note your endpoint and deployment name

### 3. Configure authentication

You can use either API key authentication or Azure Active Directory authentication.

#### Option A: API Key Authentication

Set the following environment variables:

```bash
# Windows (PowerShell)
$env:AZURE_OPENAI_ENDPOINT="https://your-resource.openai.azure.com/"
$env:AZURE_OPENAI_API_KEY="your-api-key"
$env:AZURE_OPENAI_DEPLOYMENT_NAME="your-deployment-name"

# Linux/macOS
export AZURE_OPENAI_ENDPOINT="https://your-resource.openai.azure.com/"
export AZURE_OPENAI_API_KEY="your-api-key"
export AZURE_OPENAI_DEPLOYMENT_NAME="your-deployment-name"
```

#### Option B: Azure Active Directory Authentication

If you don't set `AZURE_OPENAI_API_KEY`, the application will use Azure AD authentication.

Set the following environment variables:

```bash
# Windows (PowerShell)
$env:AZURE_OPENAI_ENDPOINT="https://your-resource.openai.azure.com/"
$env:AZURE_OPENAI_DEPLOYMENT_NAME="your-deployment-name"

# Linux/macOS
export AZURE_OPENAI_ENDPOINT="https://your-resource.openai.azure.com/"
export AZURE_OPENAI_DEPLOYMENT_NAME="your-deployment-name"
```

Make sure you're logged in to Azure CLI:

```bash
az login
```

## Build and Run

### Build the project

```bash
mvn clean compile
```

### Run the sample

```bash
mvn exec:java
```

### Run tests

```bash
mvn test
```

## Project Structure

```
sample-azure-ai-openai/
├── pom.xml
├── README.md
├── src/
│   ├── main/
│   │   └── java/
│   │       └── io/
│   │           └── srnagar/
│   │               └── sample/
│   │                   └── azure/
│   │                       └── openai/
│   │                           └── AzureOpenAISample.java
│   └── test/
│       └── java/
│           └── io/
│               └── srnagar/
│                   └── sample/
│                       └── azure/
│                           └── openai/
│                               └── AzureOpenAISampleTest.java
```

## Sample Features

The sample demonstrates:

1. **Text Completion**: Using the legacy completions API
2. **Chat Completion**: Using the chat completions API with system and user messages
3. **Authentication**: Both API key and Azure AD authentication methods
4. **Error Handling**: Basic error handling and environment variable validation

## Dependencies

- `azure-ai-openai`: Azure AI OpenAI client library
- `azure-identity`: Azure authentication library
- `slf4j-simple`: Simple logging implementation
- `junit-jupiter`: Testing framework

## Troubleshooting

### Common Issues

1. **Missing environment variables**: Make sure all required environment variables are set
2. **Authentication errors**: Verify your API key or Azure AD permissions
3. **Model not found**: Ensure your deployment name matches the actual deployment in Azure
4. **Network issues**: Check your network connectivity and firewall settings

### Getting Help

- [Azure OpenAI documentation](https://docs.microsoft.com/en-us/azure/cognitive-services/openai/)
- [Azure SDK for Java documentation](https://docs.microsoft.com/en-us/azure/developer/java/)
- [Azure Identity documentation](https://docs.microsoft.com/en-us/java/api/overview/azure/identity-readme)