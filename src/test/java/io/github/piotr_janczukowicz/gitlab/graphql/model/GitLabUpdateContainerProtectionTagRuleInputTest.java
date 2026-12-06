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
class GitLabUpdateContainerProtectionTagRuleInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabUpdateContainerProtectionTagRuleInputBuilder builder =
                GitLabUpdateContainerProtectionTagRuleInputBuilder.builder(
                                ModelCatalogFixtures.updateContainerProtectionTagRuleInput())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdateContainerProtectionTagRuleInput input =
                GitLabUpdateContainerProtectionTagRuleInputBuilder.builder()
                        .id("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdateContainerProtectionTagRuleInput input =
                GitLabUpdateContainerProtectionTagRuleInputBuilder.builder()
                        .clientMutationId("x")
                        .id("x")
                        .tagNamePattern("x")
                        .minimumAccessLevelForDelete(
                                OptionalNull.of(GitLabContainerProtectionTagRuleAccessLevel.MAINTAINER))
                        .minimumAccessLevelForPush(
                                OptionalNull.of(GitLabContainerProtectionTagRuleAccessLevel.MAINTAINER))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("tagNamePattern", "x"),
                        entry("minimumAccessLevelForDelete", "MAINTAINER"),
                        entry("minimumAccessLevelForPush", "MAINTAINER"));
    }

    @Test
    void toVariable_shouldSendNull_whenMinimumAccessLevelForDeleteIsExplicitlyNull() {
        final GitLabUpdateContainerProtectionTagRuleInput input =
                GitLabUpdateContainerProtectionTagRuleInputBuilder.builder()
                        .id("x")
                        .minimumAccessLevelForDelete(OptionalNull.ofNull())
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("minimumAccessLevelForDelete", null);
    }

    @Test
    void toVariable_shouldSendNull_whenMinimumAccessLevelForPushIsExplicitlyNull() {
        final GitLabUpdateContainerProtectionTagRuleInput input =
                GitLabUpdateContainerProtectionTagRuleInputBuilder.builder()
                        .id("x")
                        .minimumAccessLevelForPush(OptionalNull.ofNull())
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsEntry("minimumAccessLevelForPush", null);
    }
}
