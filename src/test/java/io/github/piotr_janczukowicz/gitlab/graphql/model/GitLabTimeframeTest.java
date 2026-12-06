package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTimeframeTest {

    @Test
    void constructor_shouldRefuseNull_whenStartIsNull() {
        final GitLabTimeframeBuilder builder =
                GitLabTimeframeBuilder.builder(ModelCatalogFixtures.timeframe()).start(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("start");
    }

    @Test
    void constructor_shouldRefuseNull_whenEndIsNull() {
        final GitLabTimeframeBuilder builder =
                GitLabTimeframeBuilder.builder(ModelCatalogFixtures.timeframe()).end(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("end");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabTimeframe input = GitLabTimeframeBuilder.builder()
                .start(LocalDate.of(2024, 5, 1))
                .end(LocalDate.of(2024, 5, 1))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("start", "2024-05-01"), entry("end", "2024-05-01"));
    }
}
