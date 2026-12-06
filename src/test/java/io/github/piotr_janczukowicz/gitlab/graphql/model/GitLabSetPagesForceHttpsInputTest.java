package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSetPagesForceHttpsInputTest {

    @Test
    void constructor_shouldRefuseNull_whenValueIsNull() {
        final GitLabSetPagesForceHttpsInputBuilder builder = GitLabSetPagesForceHttpsInputBuilder.builder(
                        ModelCatalogFixtures.setPagesForceHttpsInput())
                .value(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenProjectPathIsNull() {
        final GitLabSetPagesForceHttpsInputBuilder builder = GitLabSetPagesForceHttpsInputBuilder.builder(
                        ModelCatalogFixtures.setPagesForceHttpsInput())
                .projectPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectPath");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabSetPagesForceHttpsInput input = GitLabSetPagesForceHttpsInputBuilder.builder()
                .value(true)
                .projectPath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("value", true), entry("projectPath", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabSetPagesForceHttpsInput input = GitLabSetPagesForceHttpsInputBuilder.builder()
                .clientMutationId("x")
                .value(true)
                .projectPath("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("value", true), entry("projectPath", "x"));
    }
}
