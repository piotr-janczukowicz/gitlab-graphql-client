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
class GitLabCreateTerraformStateProtectionRuleInputTest {

    private static GitLabCreateTerraformStateProtectionRuleInputBuilder valid() {
        return GitLabCreateTerraformStateProtectionRuleInputBuilder.builder(
                ModelCatalogFixtures.createTerraformStateProtectionRuleInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("projectPath", valid().projectPath(null)),
                Arguments.of("stateName", valid().stateName(null)),
                Arguments.of("minimumAccessLevelForWrite", valid().minimumAccessLevelForWrite(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabCreateTerraformStateProtectionRuleInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCreateTerraformStateProtectionRuleInput input =
                GitLabCreateTerraformStateProtectionRuleInputBuilder.builder()
                        .projectPath("x")
                        .stateName("x")
                        .minimumAccessLevelForWrite(GitLabTerraformStateProtectionRuleAccessLevel.DEVELOPER)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("projectPath", "x"),
                        entry("stateName", "x"),
                        entry("minimumAccessLevelForWrite", "DEVELOPER"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCreateTerraformStateProtectionRuleInput input =
                GitLabCreateTerraformStateProtectionRuleInputBuilder.builder()
                        .clientMutationId("x")
                        .projectPath("x")
                        .stateName("x")
                        .minimumAccessLevelForWrite(GitLabTerraformStateProtectionRuleAccessLevel.DEVELOPER)
                        .allowedFrom(GitLabTerraformStateProtectionRuleAllowedFrom.ANYWHERE)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("stateName", "x"),
                        entry("minimumAccessLevelForWrite", "DEVELOPER"),
                        entry("allowedFrom", "ANYWHERE"));
    }
}
