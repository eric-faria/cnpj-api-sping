package com.ericfaria.cnpj_api_spring

import com.ericfaria.lib.CnpjValidator
import com.ericfaria.lib.PixE2eIdValidator
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

data class ValidateRequest(val type: String, val document: String)
data class ValidateResponse(val document: String, val type: String, val isValid: Boolean, val message: String)

@RestController
@RequestMapping("/api")
class ValidationController {

    @PostMapping("/validate")
    fun validate(@RequestBody request: ValidateRequest): ResponseEntity<Any> {
        return when (request.type) {
            "CNPJ" -> {
                val isValid = CnpjValidator.isValid(request.document)
                val message = if (isValid) "CNPJ Alfanumérico validado com sucesso!" else "CNPJ inválido pela regra da RFB."
                ResponseEntity.ok(ValidateResponse(request.document, request.type, isValid, message))
            }
            "E2E_PIX" -> {
                val isValid = PixE2eIdValidator.isValid(request.document)
                val message = if (isValid) "End-to-End ID do Pix estruturalmente correto!" else "E2E ID fora do padrão do Bacen."
                ResponseEntity.ok(ValidateResponse(request.document, request.type, isValid, message))
            }
            else -> {
                ResponseEntity.badRequest().body(mapOf("error" to "Tipo inválido. Use 'CNPJ' ou 'E2E_PIX'."))
            }
        }
    }
}