package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectTrackedContextInputTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectTrackedContextInputBuilder builder = GitLabProjectTrackedContextInputBuilder.builder(
                        ModelCatalogFixtures.projectTrackedContextInput())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final GitLabProjectTrackedContextInputBuilder builder = GitLabProjectTrackedContextInputBuilder.builder(
                        ModelCatalogFixtures.projectTrackedContextInput())
                .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabProjectTrackedContextInput input = GitLabProjectTrackedContextInputBuilder.builder()
                .name("x")
                .type(GitLabProjectTrackedContext.BRANCH)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"), entry("type", "BRANCH"));
    }
}
