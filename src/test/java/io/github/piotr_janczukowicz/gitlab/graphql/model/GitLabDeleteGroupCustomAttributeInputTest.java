package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDeleteGroupCustomAttributeInputTest {

    @Test
    void constructor_shouldRefuseNull_whenGroupPathIsNull() {
        final GitLabDeleteGroupCustomAttributeInputBuilder builder =
                GitLabDeleteGroupCustomAttributeInputBuilder.builder(
                                ModelCatalogFixtures.deleteGroupCustomAttributeInput())
                        .groupPath(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupPath");
    }

    @Test
    void constructor_shouldRefuseNull_whenKeyIsNull() {
        final GitLabDeleteGroupCustomAttributeInputBuilder builder =
                GitLabDeleteGroupCustomAttributeInputBuilder.builder(
                                ModelCatalogFixtures.deleteGroupCustomAttributeInput())
                        .key(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("key");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabDeleteGroupCustomAttributeInput input = GitLabDeleteGroupCustomAttributeInputBuilder.builder()
                .groupPath("x")
                .key("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("groupPath", "x"), entry("key", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabDeleteGroupCustomAttributeInput input = GitLabDeleteGroupCustomAttributeInputBuilder.builder()
                .clientMutationId("x")
                .groupPath("x")
                .key("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("groupPath", "x"), entry("key", "x"));
    }
}
