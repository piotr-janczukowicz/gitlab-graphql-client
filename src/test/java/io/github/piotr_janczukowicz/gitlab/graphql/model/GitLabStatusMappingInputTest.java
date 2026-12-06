package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabStatusMappingInputTest {

    @Test
    void constructor_shouldRefuseNull_whenOldStatusIdIsNull() {
        final GitLabStatusMappingInputBuilder builder = GitLabStatusMappingInputBuilder.builder(
                        ModelCatalogFixtures.statusMappingInput())
                .oldStatusId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("oldStatusId");
    }

    @Test
    void constructor_shouldRefuseNull_whenNewStatusIdIsNull() {
        final GitLabStatusMappingInputBuilder builder = GitLabStatusMappingInputBuilder.builder(
                        ModelCatalogFixtures.statusMappingInput())
                .newStatusId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("newStatusId");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabStatusMappingInput input = GitLabStatusMappingInputBuilder.builder()
                .oldStatusId("x")
                .newStatusId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("oldStatusId", "x"), entry("newStatusId", "x"));
    }
}
