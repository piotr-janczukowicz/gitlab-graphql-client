package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserGroupCalloutCreateInputTest {

    @Test
    void constructor_shouldRefuseNull_whenFeatureNameIsNull() {
        final GitLabUserGroupCalloutCreateInputBuilder builder = GitLabUserGroupCalloutCreateInputBuilder.builder(
                        ModelCatalogFixtures.userGroupCalloutCreateInput())
                .featureName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("featureName");
    }

    @Test
    void constructor_shouldRefuseNull_whenGroupIdIsNull() {
        final GitLabUserGroupCalloutCreateInputBuilder builder = GitLabUserGroupCalloutCreateInputBuilder.builder(
                        ModelCatalogFixtures.userGroupCalloutCreateInput())
                .groupId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUserGroupCalloutCreateInput input = GitLabUserGroupCalloutCreateInputBuilder.builder()
                .featureName("x")
                .groupId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("featureName", "x"), entry("groupId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUserGroupCalloutCreateInput input = GitLabUserGroupCalloutCreateInputBuilder.builder()
                .clientMutationId("x")
                .featureName("x")
                .groupId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("featureName", "x"), entry("groupId", "x"));
    }
}
