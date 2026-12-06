package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetColorInputTest {

    @Test
    void constructor_shouldRefuseNull_whenColorIsNull() {
        final GitLabWorkItemWidgetColorInputBuilder builder = GitLabWorkItemWidgetColorInputBuilder.builder(
                        ModelCatalogFixtures.workItemWidgetColorInput())
                .color(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("color");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemWidgetColorInput input =
                GitLabWorkItemWidgetColorInputBuilder.builder().color("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("color", "x"));
    }
}
