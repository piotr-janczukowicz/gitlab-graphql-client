package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetProgressInputTest {

    @Test
    void constructor_shouldRefuseNull_whenCurrentValueIsNull() {
        final GitLabWorkItemWidgetProgressInputBuilder builder = GitLabWorkItemWidgetProgressInputBuilder.builder(
                        ModelCatalogFixtures.workItemWidgetProgressInput())
                .currentValue(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("currentValue");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemWidgetProgressInput input = GitLabWorkItemWidgetProgressInputBuilder.builder()
                .currentValue(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("currentValue", 1));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemWidgetProgressInput input = GitLabWorkItemWidgetProgressInputBuilder.builder()
                .currentValue(1)
                .startValue(1)
                .endValue(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("currentValue", 1), entry("startValue", 1), entry("endValue", 1));
    }
}
