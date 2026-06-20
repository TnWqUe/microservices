package com.example.controller;

import com.example.constants.OlympicRoundsConstants;
import com.example.dto.ErrorResponseDto;
import com.example.dto.OlympicRoundsContactInfoDto;
import com.example.dto.OlympicRoundsDto;
import com.example.dto.ResponseDto;
import com.example.service.IOlympicRoundsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Tag(
        name = "CRUD REST APIs for OlympicRounds in MPEI",
        description = "CRUD REST APIs in MPEI to CREATE, UPDATE, FETCH AND DELETE OlympicRound details"
)
@RestController
@RequestMapping(path="/api", produces = {MediaType.APPLICATION_JSON_VALUE})
@Validated
public class OlympicRoundsController {

    private static final Logger logger = LoggerFactory.getLogger(OlympicRoundsController.class);

    private final IOlympicRoundsService iOlympicRoundsService;

    public OlympicRoundsController(IOlympicRoundsService iOlympicRoundsService) {
        this.iOlympicRoundsService = iOlympicRoundsService;
    }

    @Autowired
    private Environment environment;

    @Autowired
    private OlympicRoundsContactInfoDto olympicRoundsContactInfoDto;

    @Value("${build.version}")
    private String buildVersion;

    @Operation(
            summary = "Create OlympicRound REST API",
            description = "REST API to create new OlympicRound inside MPEI"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "HTTP Status CREATED"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createOlympicRound(@Valid @RequestParam
                                                    @Pattern(regexp="(^$|[0-9]{10})", message = "Mobile number must be 10 digits")
                                                    String mobileNumber) {
        iOlympicRoundsService.createOlympicRounds(mobileNumber);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto(OlympicRoundsConstants.STATUS_201, OlympicRoundsConstants.MESSAGE_201));
    }

    @Operation(
            summary = "Fetch OlympicRound Details REST API",
            description = "REST API to fetch OlympicRound details based on a mobile number"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    @GetMapping("/fetch")
    public ResponseEntity<OlympicRoundsDto> fetchOlympicRoundDetails(@RequestHeader("example-correlation-id") String correlationId,
                                                         @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile number must be 10 digits")
                                                         String mobileNumber) {
        logger.debug("fetchOlympicRoundDetails method start");
        OlympicRoundsDto olympicRoundsDto = iOlympicRoundsService.fetchOlympicRounds(mobileNumber);
        logger.debug("fetchOlympicRoundDetails method end");
        return ResponseEntity.status(HttpStatus.OK).body(olympicRoundsDto);
    }

    @Operation(
            summary = "Update OlympicRound Details REST API",
            description = "REST API to update olympic round details based on a card number"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "417",
                    description = "Expectation Failed"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateOlympicRoundDetails(@Valid @RequestBody OlympicRoundsDto olympicRoundsDto) {
        boolean isUpdated = iOlympicRoundsService.updateOlympicRounds(olympicRoundsDto);
        if(isUpdated) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto(OlympicRoundsConstants.STATUS_200, OlympicRoundsConstants.MESSAGE_200));
        }else{
            return ResponseEntity
                    .status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto(OlympicRoundsConstants.STATUS_417, OlympicRoundsConstants.MESSAGE_417_UPDATE));
        }
    }

    @Operation(
            summary = "Delete Course Details REST API",
            description = "REST API to delete Course details based on a mobile number"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "417",
                    description = "Expectation Failed"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> deleteOlympicRoundDetails(@RequestParam
                                                           @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile number must be 10 digits")
                                                           String mobileNumber) {
        boolean isDeleted = iOlympicRoundsService.deleteOlympicRounds(mobileNumber);
        if(isDeleted) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto(OlympicRoundsConstants.STATUS_200, OlympicRoundsConstants.MESSAGE_200));
        }else{
            return ResponseEntity
                    .status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto(OlympicRoundsConstants.STATUS_417, OlympicRoundsConstants.MESSAGE_417_DELETE));
        }
    }

    @Operation(
            summary = "Get Build Version",
            description = "Получение информации о сборке в микросервисе олимпиадных туров"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    }
    )
    @GetMapping("/build-version")
    public ResponseEntity<String> getBuildVersion() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(buildVersion);
    }

    @Operation(
            summary = "Get Java Version",
            description = "Получение информации о версии Java в микросервисе олимпиадных туров"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    }
    )
    @GetMapping("/java-version")
    public ResponseEntity<String> getJavaVersion() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(environment.getProperty("JAVA_HOME"));
    }

    @Operation(
            summary = "Get Contact Info",
            description = "Контактная информация, по которой можно связаться в случае возникновения проблем"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    }
    )
    @GetMapping("/contact-info")
    public ResponseEntity<OlympicRoundsContactInfoDto> getContactInfo() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(olympicRoundsContactInfoDto);
    }
}
