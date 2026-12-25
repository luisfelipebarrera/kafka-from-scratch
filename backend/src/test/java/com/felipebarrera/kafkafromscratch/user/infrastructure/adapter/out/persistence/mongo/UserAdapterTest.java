package com.felipebarrera.kafkafromscratch.user.infrastructure.adapter.out.persistence.mongo;

import com.felipebarrera.kafkafromscratch.user.domain.model.User;
import com.felipebarrera.kafkafromscratch.user.infrastructure.adapter.out.persistence.document.UserDocument;
import com.felipebarrera.kafkafromscratch.user.infrastructure.adapter.out.persistence.repository.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;

import java.util.UUID;

import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
class UserAdapterTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserMongoAdapter userAdapter;

    private User testUser;
    private UserDocument testUserDocument;

    @BeforeEach
    void setUp() {
        UUID uuid = UUID.randomUUID();
        testUser = new User(uuid, "John", "Doe", "test@example.com", "CHATMODEL1");
        testUserDocument = new UserDocument(uuid.toString(), testUser.email(), testUser.firstName(),
                testUser.lastName(), testUser.defaulAiModel());
    }

    @Test
    void shouldFindUserByEmailWhenUserExists() {
        // ARRANGE
        String email = testUser.email();

        // Configuramos el mock: Devolver el usuario si se busca por ID.
        when(userRepository.findByEmail(email)).thenReturn(Mono.just(testUserDocument));

        // ACT
        Mono<User> resultMono = userAdapter.findByEmail(email);

        // ASSERT
        resultMono.doOnNext(foundUser -> {
            assertThat(foundUser).isNotNull();
            assertThat(foundUser.email()).isEqualTo(email);
        }).block();

        verify(userRepository, times(1)).findByEmail(email);
    }

    @Test
    void shouldReturnEmptyMonoWhenUserDoesNotExist() {
        // ARRANGE
        String nonExistentEmail = "any@example.com";

        when(userRepository.findByEmail(nonExistentEmail)).thenReturn(Mono.empty());

        // ACT
        Mono<User> resultMono = userAdapter.findByEmail(nonExistentEmail);

        // ASSERT
        resultMono.block();

        verify(userRepository, times(1)).findByEmail(nonExistentEmail);
    }

}
