package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCreateContainerProtectionRepositoryRuleInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabCreateContainerProtectionRepositoryRuleInputBuilder builder =
                GitLabCreateContainerProtectionRepositoryRuleInputBuilder.builder(
                                ModelCatalogFixtures.createContainerProtectionRepositoryRuleInput())
                        .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenRepositoryPathPatternIsNull() {
        final GitLabCreateContainerProtectionRepositoryRuleInputBuilder builder =
                GitLabCreateContainerProtectionRepositoryRuleInputBuilder.builder(
                                ModelCatalogFixtures.createContainerProtectionRepositoryRuleInput())
                        .repositoryPathPattern(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryPathPattern");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCreateContainerProtectionRepositoryRuleInput input =
                GitLabCreateContainerProtectionRepositoryRuleInputBuilder.builder()
                        .projectPath("x")
                        .repositoryPathPattern("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"), entry("repositoryPathPattern", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCreateContainerProtectionRepositoryRuleInput input =
                GitLabCreateContainerProtectionRepositoryRuleInputBuilder.builder()
                        .clientMutationId("x")
                        .projectPath("x")
                        .repositoryPathPattern("x")
                        .minimumAccessLevelForDelete(GitLabContainerProtectionRepositoryRuleAccessLevel.MAINTAINER)
                        .minimumAccessLevelForPush(GitLabContainerProtectionRepositoryRuleAccessLevel.MAINTAINER)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("repositoryPathPattern", "x"),
                        entry("minimumAccessLevelForDelete", "MAINTAINER"),
                        entry("minimumAccessLevelForPush", "MAINTAINER"));
    }
}
