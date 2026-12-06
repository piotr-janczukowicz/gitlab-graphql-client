package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCreateValueStreamStageInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabCreateValueStreamStageInputBuilder builder = GitLabCreateValueStreamStageInputBuilder.builder(
                        ModelCatalogFixtures.createValueStreamStageInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCreateValueStreamStageInput input =
                GitLabCreateValueStreamStageInputBuilder.builder().name("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCreateValueStreamStageInput input = GitLabCreateValueStreamStageInputBuilder.builder()
                .name("x")
                .custom(true)
                .endEventIdentifier(GitLabValueStreamStageEvent.ISSUE_CREATED)
                .endEventLabelId("x")
                .hidden(true)
                .startEventIdentifier(GitLabValueStreamStageEvent.ISSUE_CREATED)
                .startEventLabelId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("name", "x"),
                        entry("custom", true),
                        entry("endEventIdentifier", "ISSUE_CREATED"),
                        entry("endEventLabelId", "x"),
                        entry("hidden", true),
                        entry("startEventIdentifier", "ISSUE_CREATED"),
                        entry("startEventLabelId", "x"));
    }
}
