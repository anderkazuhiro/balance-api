package com.balance.config

import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider
import software.amazon.awssdk.regions.Region
import software.amazon.awssdk.services.sqs.SqsClient
import java.net.URI


@Configuration
class AwsConfig {
    
    @Value("\${aws.sqs.endpoint}")
    private lateinit var endpoint: String
    
    @Value("\${aws.sqs.region}")
    private lateinit var region: String
    
    @Value("\${aws.sqs.access-key}")
    private lateinit var accessKey: String
    
    @Value("\${aws.sqs.secret-key}")
    private lateinit var secretKey: String
    
    @Bean
    fun sqsClient(): SqsClient {
        val credentials = AwsBasicCredentials.create(accessKey, secretKey)
        val credentialsProvider = StaticCredentialsProvider.create(credentials)
        
        return SqsClient.builder()
            .endpointOverride(URI.create(endpoint))
            .region(Region.of(region))
            .credentialsProvider(credentialsProvider)
            .build()
    }
}
