package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDeleteUserCustomAttributeInputTest {

    @Test
    void constructor_shouldRefuseNull_whenUserIdIsNull() {
        final GitLabDeleteUserCustomAttributeInputBuilder builder = GitLabDeleteUserCustomAttributeInputBuilder.builder(
                        ModelCatalogFixtures.deleteUserCustomAttributeInput())
                .userId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("userId");
    }

    @Test
    void constructor_shouldRefuseNull_whenKeyIsNull() {
        final GitLabDeleteUserCustomAttributeInputBuilder builder = GitLabDeleteUserCustomAttributeInputBuilder.builder(
                        ModelCatalogFixtures.deleteUserCustomAttributeInput())
                .key(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("key");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabDeleteUserCustomAttributeInput input = GitLabDeleteUserCustomAttributeInputBuilder.builder()
                .userId("x")
                .key("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("userId", "x"), entry("key", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabDeleteUserCustomAttributeInput input = GitLabDeleteUserCustomAttributeInputBuilder.builder()
                .clientMutationId("x")
                .userId("x")
                .key("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("userId", "x"), entry("key", "x"));
    }
}
