package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectStatisticsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"buildArtifactsSize\":1.5" + "," + "\"commitCount\":1.5" + ","
            + "\"containerRegistrySize\":1.5" + "," + "\"costFactoredBuildArtifactsSize\":1.5" + ","
            + "\"costFactoredLfsObjectsSize\":1.5" + "," + "\"costFactoredPackagesSize\":1.5" + ","
            + "\"costFactoredRepositorySize\":1.5" + "," + "\"costFactoredSnippetsSize\":1.5" + ","
            + "\"costFactoredStorageSize\":1.5" + "," + "\"costFactoredWikiSize\":1.5" + "," + "\"lfsObjectsSize\":1.5"
            + "," + "\"packagesSize\":1.5" + "," + "\"pipelineArtifactsSize\":1.5" + "," + "\"repositorySize\":1.5"
            + "," + "\"snippetsSize\":1.5" + "," + "\"storageSize\":1.5" + "," + "\"uploadsSize\":1.5" + ","
            + "\"wikiSize\":1.5" + "}";

    private static List<Object> readWithArguments(final GitLabProjectStatisticsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.buildArtifactsSize());
        values.add(selector.commitCount());
        values.add(selector.containerRegistrySize());
        values.add(selector.costFactoredBuildArtifactsSize());
        values.add(selector.costFactoredLfsObjectsSize());
        values.add(selector.costFactoredPackagesSize());
        values.add(selector.costFactoredRepositorySize());
        values.add(selector.costFactoredSnippetsSize());
        values.add(selector.costFactoredStorageSize());
        values.add(selector.costFactoredWikiSize());
        values.add(selector.lfsObjectsSize());
        values.add(selector.packagesSize());
        values.add(selector.pipelineArtifactsSize());
        values.add(selector.repositorySize());
        values.add(selector.snippetsSize());
        values.add(selector.storageSize());
        values.add(selector.uploadsSize());
        values.add(selector.wikiSize());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProjectStatisticsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProjectStatisticsSelectorImpl::new,
                GitLabProjectStatisticsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1.5, 1.5, 1.5, 1.5, 1.5, 1.5, 1.5, 1.5, 1.5, 1.5, 1.5, 1.5, 1.5, 1.5, 1.5, 1.5, 1.5, 1.5);
    }
}
