package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeTrainsDeleteCarInputTest {

    @Test
    void constructor_shouldRefuseNull_whenCarIdIsNull() {
        final GitLabMergeTrainsDeleteCarInputBuilder builder = GitLabMergeTrainsDeleteCarInputBuilder.builder(
                        ModelCatalogFixtures.mergeTrainsDeleteCarInput())
                .carId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("carId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabMergeTrainsDeleteCarInput input =
                GitLabMergeTrainsDeleteCarInputBuilder.builder().carId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("carId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabMergeTrainsDeleteCarInput input = GitLabMergeTrainsDeleteCarInputBuilder.builder()
                .clientMutationId("x")
                .carId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("carId", "x"));
    }
}
