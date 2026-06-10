package nl.novi.springboothuiswerkles1.dto;

public record PublisherResponseDto(
        Long id,
        String name,
        String address,
        String contactDetails
) {}
