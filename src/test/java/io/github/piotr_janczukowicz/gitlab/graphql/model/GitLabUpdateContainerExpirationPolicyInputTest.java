package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUpdateContainerExpirationPolicyInputTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabUpdateContainerExpirationPolicyInputBuilder builder =
                GitLabUpdateContainerExpirationPolicyInputBuilder.builder(
                                ModelCatalogFixtures.updateContainerExpirationPolicyInput())
                        .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUpdateContainerExpirationPolicyInput input =
                GitLabUpdateContainerExpirationPolicyInputBuilder.builder()
                        .projectPath("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("projectPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUpdateContainerExpirationPolicyInput input =
                GitLabUpdateContainerExpirationPolicyInputBuilder.builder()
                        .clientMutationId("x")
                        .projectPath("x")
                        .enabled(true)
                        .cadence(GitLabContainerExpirationPolicyCadenceEnum.EVERY_DAY)
                        .olderThan(GitLabContainerExpirationPolicyOlderThanEnum.ONE_DAY)
                        .keepN(GitLabContainerExpirationPolicyKeepEnum.ONE_TAG)
                        .nameRegex("x")
                        .nameRegexKeep("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("projectPath", "x"),
                        entry("enabled", true),
                        entry("cadence", "EVERY_DAY"),
                        entry("olderThan", "ONE_DAY"),
                        entry("keepN", "ONE_TAG"),
                        entry("nameRegex", "x"),
                        entry("nameRegexKeep", "x"));
    }
}
