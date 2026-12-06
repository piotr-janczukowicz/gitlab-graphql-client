package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAggregationOrderTest {

    @Test
    void constructor_shouldRefuseNull_whenDirectionIsNull() {
        final GitLabAggregationOrderBuilder builder = GitLabAggregationOrderBuilder.builder(
                        ModelCatalogFixtures.aggregationOrder())
                .direction(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("direction");
    }

    @Test
    void constructor_shouldRefuseNull_whenIdentifierIsNull() {
        final GitLabAggregationOrderBuilder builder = GitLabAggregationOrderBuilder.builder(
                        ModelCatalogFixtures.aggregationOrder())
                .identifier(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("identifier");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAggregationOrder input = GitLabAggregationOrderBuilder.builder()
                .direction(GitLabSortDirectionEnum.ASC)
                .identifier("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("direction", "ASC"), entry("identifier", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAggregationOrder input = GitLabAggregationOrderBuilder.builder()
                .direction(GitLabSortDirectionEnum.ASC)
                .identifier("x")
                .parameters(GitLabJson.of("text"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("direction", "ASC"),
                        entry("identifier", "x"),
                        entry("parameters", GitLabJson.of("text")));
    }
}
