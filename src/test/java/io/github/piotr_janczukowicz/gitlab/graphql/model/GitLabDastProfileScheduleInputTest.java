package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDastProfileScheduleInputTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabDastProfileScheduleInput input =
                GitLabDastProfileScheduleInputBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabDastProfileScheduleInput input = GitLabDastProfileScheduleInputBuilder.builder()
                .active(true)
                .startsAt(Instant.parse("2024-05-01T10:15:30Z"))
                .timezone("x")
                .cadence(GitLabDastProfileCadenceInputBuilder.builder().build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("active", true),
                        entry("startsAt", "2024-05-01T10:15:30Z"),
                        entry("timezone", "x"),
                        entry("cadence", Map.ofEntries()));
    }
}
