package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemWidgetNotificationsUpdateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenSubscribedIsNull() {
        final GitLabWorkItemWidgetNotificationsUpdateInputBuilder builder =
                GitLabWorkItemWidgetNotificationsUpdateInputBuilder.builder(
                                ModelCatalogFixtures.workItemWidgetNotificationsUpdateInput())
                        .subscribed(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("subscribed");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemWidgetNotificationsUpdateInput input =
                GitLabWorkItemWidgetNotificationsUpdateInputBuilder.builder()
                        .subscribed(true)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("subscribed", true));
    }
}
