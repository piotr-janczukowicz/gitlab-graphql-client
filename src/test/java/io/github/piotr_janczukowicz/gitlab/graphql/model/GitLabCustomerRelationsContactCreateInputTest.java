package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabCustomerRelationsContactCreateInputTest {

    private static GitLabCustomerRelationsContactCreateInputBuilder valid() {
        return GitLabCustomerRelationsContactCreateInputBuilder.builder(
                ModelCatalogFixtures.customerRelationsContactCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("groupId", valid().groupId(null)),
                Arguments.of("firstName", valid().firstName(null)),
                Arguments.of("lastName", valid().lastName(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabCustomerRelationsContactCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCustomerRelationsContactCreateInput input =
                GitLabCustomerRelationsContactCreateInputBuilder.builder()
                        .groupId("x")
                        .firstName("x")
                        .lastName("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("groupId", "x"), entry("firstName", "x"), entry("lastName", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCustomerRelationsContactCreateInput input =
                GitLabCustomerRelationsContactCreateInputBuilder.builder()
                        .clientMutationId("x")
                        .groupId("x")
                        .organizationId("x")
                        .firstName("x")
                        .lastName("x")
                        .phone("x")
                        .email("x")
                        .description("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("groupId", "x"),
                        entry("organizationId", "x"),
                        entry("firstName", "x"),
                        entry("lastName", "x"),
                        entry("phone", "x"),
                        entry("email", "x"),
                        entry("description", "x"));
    }
}
