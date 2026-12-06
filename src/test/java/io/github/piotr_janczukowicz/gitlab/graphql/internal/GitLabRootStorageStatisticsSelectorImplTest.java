package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabRootStorageStatisticsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"buildArtifactsSize\":1.5" + "," + "\"containerRegistrySize\":1.5"
            + "," + "\"containerRegistrySizeIsEstimated\":true" + "," + "\"costFactoredStorageSize\":1.5" + ","
            + "\"dependencyProxySize\":1.5" + "," + "\"lfsObjectsSize\":1.5" + "," + "\"packagesSize\":1.5" + ","
            + "\"pipelineArtifactsSize\":1.5" + "," + "\"registrySizeEstimated\":true" + "," + "\"repositorySize\":1.5"
            + "," + "\"snippetsSize\":1.5" + "," + "\"storageSize\":1.5" + "," + "\"uploadsSize\":1.5" + ","
            + "\"wikiSize\":1.5" + "}";

    private static List<Object> readWithArguments(final GitLabRootStorageStatisticsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.buildArtifactsSize());
        values.add(selector.containerRegistrySize());
        values.add(selector.containerRegistrySizeIsEstimated());
        values.add(selector.costFactoredStorageSize());
        values.add(selector.dependencyProxySize());
        values.add(selector.lfsObjectsSize());
        values.add(selector.packagesSize());
        values.add(selector.pipelineArtifactsSize());
        values.add(selector.registrySizeEstimated());
        values.add(selector.repositorySize());
        values.add(selector.snippetsSize());
        values.add(selector.storageSize());
        values.add(selector.uploadsSize());
        values.add(selector.wikiSize());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabRootStorageStatisticsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabRootStorageStatisticsSelectorImpl::new,
                GitLabRootStorageStatisticsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, 1.5, true, 1.5, 1.5, 1.5, 1.5, 1.5, true, 1.5, 1.5, 1.5, 1.5, 1.5);
    }
}
