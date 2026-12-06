package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemRelativeDateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenAmountIsNull() {
        final GitLabWorkItemRelativeDateInputBuilder builder = GitLabWorkItemRelativeDateInputBuilder.builder(
                        ModelCatalogFixtures.workItemRelativeDateInput())
                .amount(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("amount");
    }

    @Test
    void constructor_shouldRefuseNull_whenUnitIsNull() {
        final GitLabWorkItemRelativeDateInputBuilder builder = GitLabWorkItemRelativeDateInputBuilder.builder(
                        ModelCatalogFixtures.workItemRelativeDateInput())
                .unit(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("unit");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemRelativeDateInput input = GitLabWorkItemRelativeDateInputBuilder.builder()
                .amount(1)
                .unit(GitLabWorkItemRelativeDateUnit.DAY)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("amount", 1), entry("unit", "DAY"));
    }
}
