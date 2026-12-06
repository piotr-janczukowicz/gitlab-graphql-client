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
class GitLabUpdateContainerProtectionRepositoryRuleInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabUpdateContainerProtectionRepositoryRuleInputBuilder builder =
                GitLabUpdateContainerProtectionRepositoryRuleInputBuilder.builder(
                                ModelCatalogFixtures.updateContainerProtectionRepositoryRuleInput())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdateContainerProtectionRepositoryRuleInput input =
                GitLabUpdateContainerProtectionRepositoryRuleInputBuilder.builder()
                        .id("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdateContainerProtectionRepositoryRuleInput input =
                GitLabUpdateContainerProtectionRepositoryRuleInputBuilder.builder()
                        .clientMutationId("x")
                        .id("x")
                        .repositoryPathPattern("x")
                        .minimumAccessLevelForDelete(
                                OptionalNull.of(GitLabContainerProtectionRepositoryRuleAccessLevel.MAINTAINER))
                        .minimumAccessLevelForPush(
                                OptionalNull.of(GitLabContainerProtectionRepositoryRuleAccessLevel.MAINTAINER))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("repositoryPathPattern", "x"),
                        entry("minimumAccessLevelForDelete", "MAINTAINER"),
                        entry("minimumAccessLevelForPush", "MAINTAINER"));
    }

    @Test
    void toVariable_shouldSendNull_whenMinimumAccessLevelForDeleteIsExplicitlyNull() {
        final GitLabUpdateContainerProtectionRepositoryRuleInput input =
                GitLabUpdateContainerProtectionRepositoryRuleInputBuilder.builder()
                        .id("x")
                        .minimumAccessLevelForDelete(OptionalNull.ofNull())
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("minimumAccessLevelForDelete", null);
    }

    @Test
    void toVariable_shouldSendNull_whenMinimumAccessLevelForPushIsExplicitlyNull() {
        final GitLabUpdateContainerProtectionRepositoryRuleInput input =
                GitLabUpdateContainerProtectionRepositoryRuleInputBuilder.builder()
                        .id("x")
                        .minimumAccessLevelForPush(OptionalNull.ofNull())
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("minimumAccessLevelForPush", null);
    }
}
