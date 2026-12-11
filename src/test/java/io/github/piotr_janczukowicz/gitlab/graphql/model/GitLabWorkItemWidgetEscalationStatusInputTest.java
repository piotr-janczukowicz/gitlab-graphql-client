package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetEscalationStatusInputTest {

    @Test
    void constructor_shouldRefuseNull_whenEscalationStatusIsNull() {
        final GitLabWorkItemWidgetEscalationStatusInputBuilder builder =
                GitLabWorkItemWidgetEscalationStatusInputBuilder.builder(
                                ModelCatalogFixtures.workItemWidgetEscalationStatusInput())
                        .escalationStatus(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("escalationStatus");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemWidgetEscalationStatusInput input =
                GitLabWorkItemWidgetEscalationStatusInputBuilder.builder()
                        .escalationStatus(GitLabIssueEscalationStatus.TRIGGERED)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("escalationStatus", "TRIGGERED"));
    }
}
