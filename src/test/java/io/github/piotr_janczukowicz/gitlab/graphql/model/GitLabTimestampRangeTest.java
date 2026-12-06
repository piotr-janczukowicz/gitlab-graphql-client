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
class GitLabTimestampRangeTest {

    @Test
    void constructor_shouldRefuseNull_whenStartIsNull() {
        final GitLabTimestampRangeBuilder builder = GitLabTimestampRangeBuilder.builder(
                        ModelCatalogFixtures.timestampRange())
                .start(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("start");
    }

    @Test
    void constructor_shouldRefuseNull_whenEndIsNull() {
        final GitLabTimestampRangeBuilder builder = GitLabTimestampRangeBuilder.builder(
                        ModelCatalogFixtures.timestampRange())
                .end(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("end");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabTimestampRange input = GitLabTimestampRangeBuilder.builder()
                .start(Instant.parse("2024-05-01T10:15:30Z"))
                .end(Instant.parse("2024-05-01T10:15:30Z"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("start", "2024-05-01T10:15:30Z"), entry("end", "2024-05-01T10:15:30Z"));
    }
}
