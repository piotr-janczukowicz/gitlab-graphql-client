package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDisableDevopsAdoptionNamespaceInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabDisableDevopsAdoptionNamespaceInputBuilder builder =
                GitLabDisableDevopsAdoptionNamespaceInputBuilder.builder(
                                ModelCatalogFixtures.disableDevopsAdoptionNamespaceInput())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabDisableDevopsAdoptionNamespaceInput input =
                GitLabDisableDevopsAdoptionNamespaceInputBuilder.builder()
                        .id(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabDisableDevopsAdoptionNamespaceInput input =
                GitLabDisableDevopsAdoptionNamespaceInputBuilder.builder()
                        .clientMutationId("x")
                        .id(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("id", List.of("x")));
    }
}
