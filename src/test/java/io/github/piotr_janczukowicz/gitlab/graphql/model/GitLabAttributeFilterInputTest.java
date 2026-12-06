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
class GitLabAttributeFilterInputTest {

    @Test
    void constructor_shouldRefuseNull_whenOperatorIsNull() {
        final GitLabAttributeFilterInputBuilder builder = GitLabAttributeFilterInputBuilder.builder(
                        ModelCatalogFixtures.attributeFilterInput())
                .operator(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("operator");
    }

    @Test
    void constructor_shouldRefuseNull_whenAttributesIsNull() {
        final GitLabAttributeFilterInputBuilder builder = GitLabAttributeFilterInputBuilder.builder(
                        ModelCatalogFixtures.attributeFilterInput())
                .attributes(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("attributes");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAttributeFilterInput input = GitLabAttributeFilterInputBuilder.builder()
                .operator(GitLabAttributeFilterOperator.IS_ONE_OF)
                .attributes(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("operator", "IS_ONE_OF"), entry("attributes", List.of("x")));
    }
}
