package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCreateContainerProtectionTagRuleInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabCreateContainerProtectionTagRuleInputBuilder builder =
                GitLabCreateContainerProtectionTagRuleInputBuilder.builder(
                                ModelCatalogFixtures.createContainerProtectionTagRuleInput())
                        .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenTagNamePatternIsNull() {
        final GitLabCreateContainerProtectionTagRuleInputBuilder builder =
                GitLabCreateContainerProtectionTagRuleInputBuilder.builder(
                                ModelCatalogFixtures.createContainerProtectionTagRuleInput())
                        .tagNamePattern(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("tagNamePattern");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCreateContainerProtectionTagRuleInput input =
                GitLabCreateContainerProtectionTagRuleInputBuilder.builder()
                        .projectPath("x")
                        .tagNamePattern("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("tagNamePattern", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCreateContainerProtectionTagRuleInput input =
                GitLabCreateContainerProtectionTagRuleInputBuilder.builder()
                        .clientMutationId("x")
                        .projectPath("x")
                        .tagNamePattern("x")
                        .minimumAccessLevelForDelete(GitLabContainerProtectionTagRuleAccessLevel.MAINTAINER)
                        .minimumAccessLevelForPush(GitLabContainerProtectionTagRuleAccessLevel.MAINTAINER)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("tagNamePattern", "x"),
                        entry("minimumAccessLevelForDelete", "MAINTAINER"),
                        entry("minimumAccessLevelForPush", "MAINTAINER"));
    }
}
