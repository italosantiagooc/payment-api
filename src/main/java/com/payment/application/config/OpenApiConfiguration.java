package com.payment.application.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfiguration {

  @Bean
  public OpenAPI customOpenAPI() {
    return new OpenAPI()
        .info(new Info()
            .title("Payment Application API")
            .version("1.0.0")
            .description("""
                # Payment Transfer API

                API RESTful para transferências de dinheiro entre usuários.

                ## Funcionalidades
                - Transferência de valores entre usuários COMMON e MERCHANT
                - Validação de saldo antes da transferência
                - Validação de tipo de usuário (apenas COMMON pode enviar)
                - Autorização externa obrigatória
                - Notificação após transferência bem-sucedida
                - Controle de concorrência com lock pessimista
                - Transações com estorno automático em caso de falha

                ## Regras de Negócio
                1. Usuários COMMON podem enviar e receber dinheiro
                2. Usuários MERCHANT podem apenas receber dinheiro
                3. Pagador e beneficiário devem ser diferentes
                4. Saldo deve ser suficiente para a transferência
                5. Autorização externa é obrigatória
                6. Em caso de falha na autorização, o débito é estornado

                ## Códigos de Erro
                - `VALIDATION_ERROR`: Erro de validação de entrada
                - `USER_NOT_FOUND`: Usuário não encontrado
                - `WALLET_NOT_FOUND`: Carteira não encontrada
                - `MERCHANT_CANNOT_TRANSFER`: Comerciante não pode enviar dinheiro
                - `INSUFFICIENT_BALANCE`: Saldo insuficiente
                - `SAME_USER_TRANSFER`: Pagador e beneficiário são o mesmo usuário
                - `TRANSFER_NOT_AUTHORIZED`: Transferência não autorizada pelo serviço externo
                - `INTEGRATION_ERROR`: Erro de integração com serviço externo
                """)
            .contact(new Contact()
                .name("Payment Team")
                .email("italosantiagoo22@gmail.com")))
        .addServersItem(new Server()
            .url("http://localhost:8080")
            .description("Development Server"));
  }
}