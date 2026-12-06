package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetTimeTrackingTimelogInputTest {

    @Test
    void constructor_shouldRefuseNull_whenTimeSpentIsNull() {
        final GitLabWorkItemWidgetTimeTrackingTimelogInputBuilder builder =
                GitLabWorkItemWidgetTimeTrackingTimelogInputBuilder.builder(
                                ModelCatalogFixtures.workItemWidgetTimeTrackingTimelogInput())
                        .timeSpent(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("timeSpent");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemWidgetTimeTrackingTimelogInput input =
                GitLabWorkItemWidgetTimeTrackingTimelogInputBuilder.builder()
                        .timeSpent("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("timeSpent", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemWidgetTimeTrackingTimelogInput input =
                GitLabWorkItemWidgetTimeTrackingTimelogInputBuilder.builder()
                        .timeSpent("x")
                        .spentAt(Instant.parse("2024-05-01T10:15:30Z"))
                        .summary("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("timeSpent", "x"), entry("spentAt", "2024-05-01T10:15:30Z"), entry("summary", "x"));
    }
}
