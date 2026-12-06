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
class GitLabOrganizationUserCreateInputTest {

    private static GitLabOrganizationUserCreateInputBuilder valid() {
        return GitLabOrganizationUserCreateInputBuilder.builder(ModelCatalogFixtures.organizationUserCreateInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("organizationId", valid().organizationId(null)),
                Arguments.of("username", valid().username(null)),
                Arguments.of("userType", valid().userType(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabOrganizationUserCreateInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabOrganizationUserCreateInput input = GitLabOrganizationUserCreateInputBuilder.builder()
                .organizationId("x")
                .username("x")
                .userType(GitLabOrganizationUserType.USER)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("organizationId", "x"), entry("username", "x"), entry("userType", "USER"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabOrganizationUserCreateInput input = GitLabOrganizationUserCreateInputBuilder.builder()
                .clientMutationId("x")
                .organizationId("x")
                .username("x")
                .userType(GitLabOrganizationUserType.USER)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("organizationId", "x"),
                        entry("username", "x"),
                        entry("userType", "USER"));
    }
}
