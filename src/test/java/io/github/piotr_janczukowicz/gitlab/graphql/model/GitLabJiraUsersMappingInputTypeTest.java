package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabJiraUsersMappingInputTypeTest {

    @Test
    void constructor_shouldRefuseNull_whenJiraAccountIdIsNull() {
        final GitLabJiraUsersMappingInputTypeBuilder builder = GitLabJiraUsersMappingInputTypeBuilder.builder(
                        ModelCatalogFixtures.jiraUsersMappingInputType())
                .jiraAccountId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("jiraAccountId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabJiraUsersMappingInputType input = GitLabJiraUsersMappingInputTypeBuilder.builder()
                .jiraAccountId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("jiraAccountId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabJiraUsersMappingInputType input = GitLabJiraUsersMappingInputTypeBuilder.builder()
                .gitlabId(1)
                .jiraAccountId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("gitlabId", 1), entry("jiraAccountId", "x"));
    }
}
