package com.ritacle.mmhn

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class HelloController {

    @GetMapping("/")
    fun helloSpring(): String = "Hello from SpringBoot"

}