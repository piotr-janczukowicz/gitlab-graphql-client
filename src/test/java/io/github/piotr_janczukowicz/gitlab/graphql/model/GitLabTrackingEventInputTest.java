package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTrackingEventInputTest {

    @Test
    void constructor_shouldRefuseNull_whenActionIsNull() {
        final GitLabTrackingEventInputBuilder builder = GitLabTrackingEventInputBuilder.builder(
                        ModelCatalogFixtures.trackingEventInput())
                .action(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("action");
    }

    @Test
    void constructor_shouldRefuseNull_whenCategoryIsNull() {
        final GitLabTrackingEventInputBuilder builder = GitLabTrackingEventInputBuilder.builder(
                        ModelCatalogFixtures.trackingEventInput())
                .category(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("category");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabTrackingEventInput input = GitLabTrackingEventInputBuilder.builder()
                .action("x")
                .category("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("action", "x"), entry("category", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabTrackingEventInput input = GitLabTrackingEventInputBuilder.builder()
                .action("x")
                .category("x")
                .extra(GitLabJson.of("text"))
                .label("x")
                .property("x")
                .value("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("action", "x"),
                        entry("category", "x"),
                        entry("extra", GitLabJson.of("text")),
                        entry("label", "x"),
                        entry("property", "x"),
                        entry("value", "x"));
    }
}
