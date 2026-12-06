package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserCalloutDeleteInputTest {

    @Test
    void constructor_shouldRefuseNull_whenFeatureNameIsNull() {
        final GitLabUserCalloutDeleteInputBuilder builder = GitLabUserCalloutDeleteInputBuilder.builder(
                        ModelCatalogFixtures.userCalloutDeleteInput())
                .featureName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("featureName");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabUserCalloutDeleteInput input =
                GitLabUserCalloutDeleteInputBuilder.builder().featureName("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("featureName", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabUserCalloutDeleteInput input = GitLabUserCalloutDeleteInputBuilder.builder()
                .clientMutationId("x")
                .featureName("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("featureName", "x"));
    }
}
