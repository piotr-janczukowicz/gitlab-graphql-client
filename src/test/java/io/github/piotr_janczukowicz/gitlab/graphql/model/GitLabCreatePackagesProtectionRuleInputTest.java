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
class GitLabCreatePackagesProtectionRuleInputTest {

    private static GitLabCreatePackagesProtectionRuleInputBuilder valid() {
        return GitLabCreatePackagesProtectionRuleInputBuilder.builder(
                ModelCatalogFixtures.createPackagesProtectionRuleInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("projectPath", valid().projectPath(null)),
                Arguments.of("packageNamePattern", valid().packageNamePattern(null)),
                Arguments.of("packageType", valid().packageType(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitLabCreatePackagesProtectionRuleInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCreatePackagesProtectionRuleInput input = GitLabCreatePackagesProtectionRuleInputBuilder.builder()
                .projectPath("x")
                .packageNamePattern("x")
                .packageType(GitLabPackagesProtectionRulePackageType.CONAN)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("projectPath", "x"), entry("packageNamePattern", "x"), entry("packageType", "CONAN"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCreatePackagesProtectionRuleInput input = GitLabCreatePackagesProtectionRuleInputBuilder.builder()
                .clientMutationId("x")
                .projectPath("x")
                .packageNamePattern("x")
                .packageType(GitLabPackagesProtectionRulePackageType.CONAN)
                .minimumAccessLevelForDelete(GitLabPackagesProtectionRuleAccessLevelForDelete.OWNER)
                .minimumAccessLevelForPush(GitLabPackagesProtectionRuleAccessLevel.MAINTAINER)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("packageNamePattern", "x"),
                        entry("packageType", "CONAN"),
                        entry("minimumAccessLevelForDelete", "OWNER"),
                        entry("minimumAccessLevelForPush", "MAINTAINER"));
    }
}
