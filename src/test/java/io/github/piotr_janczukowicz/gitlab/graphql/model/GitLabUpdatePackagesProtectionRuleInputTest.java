package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUpdatePackagesProtectionRuleInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabUpdatePackagesProtectionRuleInputBuilder builder =
                GitLabUpdatePackagesProtectionRuleInputBuilder.builder(
                                ModelCatalogFixtures.updatePackagesProtectionRuleInput())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdatePackagesProtectionRuleInput input =
                GitLabUpdatePackagesProtectionRuleInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdatePackagesProtectionRuleInput input = GitLabUpdatePackagesProtectionRuleInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .packageNamePattern("x")
                .packageType(GitLabPackagesProtectionRulePackageType.CONAN)
                .minimumAccessLevelForDelete(OptionalNull.of(GitLabPackagesProtectionRuleAccessLevelForDelete.OWNER))
                .minimumAccessLevelForPush(OptionalNull.of(GitLabPackagesProtectionRuleAccessLevel.MAINTAINER))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("packageNamePattern", "x"),
                        entry("packageType", "CONAN"),
                        entry("minimumAccessLevelForDelete", "OWNER"),
                        entry("minimumAccessLevelForPush", "MAINTAINER"));
    }

    @Test
    void toVariable_shouldSendNull_whenMinimumAccessLevelForDeleteIsExplicitlyNull() {
        final GitLabUpdatePackagesProtectionRuleInput input = GitLabUpdatePackagesProtectionRuleInputBuilder.builder()
                .id("x")
                .minimumAccessLevelForDelete(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("minimumAccessLevelForDelete", null);
    }

    @Test
    void toVariable_shouldSendNull_whenMinimumAccessLevelForPushIsExplicitlyNull() {
        final GitLabUpdatePackagesProtectionRuleInput input = GitLabUpdatePackagesProtectionRuleInputBuilder.builder()
                .id("x")
                .minimumAccessLevelForPush(OptionalNull.ofNull())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("minimumAccessLevelForPush", null);
    }
}
